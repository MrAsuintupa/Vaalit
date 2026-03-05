import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class Vaaliliitto {
    private String pTunnus;
    private String pNimi;
    private ArrayList<Ehdokas> pEhdokkaat;

    
    public Vaaliliitto(String pTunnus, String pNimi) {
        this.pTunnus = pTunnus;
        this.pNimi = pNimi;
        this.pEhdokkaat = new ArrayList<>();
    }
    
    public void lisaaEhdokas(Ehdokas e) {
        this.pEhdokkaat.add(e);
    }

    public String getTunnus() {
        return pTunnus;
    }

    public String getNimi() {
        return pNimi;
    }

    public ArrayList<Ehdokas> getEhdokkaat() {
        return pEhdokkaat;
    }
    

    public void laskeVertailuLuvut(){
        int aanet= 0;
        for (int i = 0; i < pEhdokkaat.size(); i++) {
            Ehdokas ehdokas = pEhdokkaat.get(i);
            aanet += ehdokas.getAanimaara();
        }
        Comparator<Ehdokas> vertailija = Comparator
        .comparing(Ehdokas::getAanimaara).reversed();
        Collections.sort(pEhdokkaat, vertailija);

        for (int i = 0; i < pEhdokkaat.size(); i++) {
            Ehdokas ehdokas = pEhdokkaat.get(i);
            double vertailuLuku = aanet / (i+1.0);
            ehdokas.setVertailuLuku(vertailuLuku);
        }
    }


}