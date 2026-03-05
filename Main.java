import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        try {
            
            ArrayList<Ehdokas> ehdokkaat = new ArrayList<>();
            HashMap<String, Vaaliliitto> puolueet = new HashMap<>();
            Scanner scanner = new Scanner(Paths.get("ehdokkaat.txt"), StandardCharsets.UTF_8);

            while (scanner.hasNextLine()) {
                String row = scanner.nextLine();
                String[] parts = row.split("\\s+");

                Ehdokas ehdokas = new Ehdokas(parts[0],
                    parts[1], parts[2], Integer.parseInt(parts[3]));
                ehdokkaat.add(ehdokas);
                
                String puolueTunnus = parts[2];
                
                if (!puolueet.containsKey(puolueTunnus)) {
                    Vaaliliitto vaaliliitto = new Vaaliliitto(puolueTunnus, puolueTunnus);
                    puolueet.put(puolueTunnus, vaaliliitto);
                }
                
                puolueet.get(puolueTunnus).lisaaEhdokas(ehdokas);
                
            }

            for (Vaaliliitto vaaliliitto :puolueet.values()){
                vaaliliitto.laskeVertailuLuvut();
            }

            Comparator<Ehdokas> vertailija = Comparator
            .comparing(Ehdokas::getVertailuLuku);
            Collections.sort(ehdokkaat, vertailija.reversed());

            for (int j = 0; j < 51; j++) {
                Ehdokas e = ehdokkaat.get(j);
                System.out.println(e.getPuolue()+ " "+e.getAanimaara()+ " " + e.getEtunimi()+" "+ e.getSukunimi());
            }
           
            PrintWriter writer = new PrintWriter("ehdokkaat.json", StandardCharsets.UTF_8);
            writer.println("[");

            int maara = 51;

            for (int i = 0; i < maara; i++) {
                Ehdokas e = ehdokkaat.get(i);
                    writer.print("  {");
                    writer.print("\"puolue\":\"" + e.getPuolue() + "\",");
                    writer.print("\"aanimaara\":" + e.getAanimaara() + ",");
                    writer.print("\"etunimi\":\"" + e.getEtunimi() + "\",");
                    writer.print("\"sukunimi\":\"" + e.getSukunimi() + "\"");
                    
                    writer.println(i < maara - 1 ? "}," : "}");
            }
            writer.println("]");
            scanner.close(); 
            writer.close();

        } catch (Exception e) {
            System.out.println("virhe");
        }
    }
    
}