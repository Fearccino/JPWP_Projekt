public class Kosz {
    String rodzaj;
    double poziomCzystosci;
    double poziomZapelnienia;
    public Kosz(String rodzaj){
        this.rodzaj = rodzaj;
        this.poziomCzystosci = 100;
        this.poziomZapelnienia = 0;
    }

    public void wrzucSmiec(Smiec smiec){
        this.poziomZapelnienia += 10.0; // jak do kosza jest wrzucany smiec to zapelenienie wzrasta o 10
        if (this.poziomZapelnienia > 100){
            this.poziomZapelnienia = 100; //zabezpieczenie przed poziomem zapełnienia > 100%
        }
        if(smiec.czyZlozony){
            this.poziomCzystosci-=30.0;
        }else{
            if (smiec.czyBrudny){
                this.poziomCzystosci -= 15.0;  // jak smiec jest brudny to poziom czystosci spada o 15
            }
            if(!smiec.docelowyKosz.equals(this.rodzaj)){
                this.poziomCzystosci-=25.0; // zle posortowany smiec powoduje spadek czystosci o 25
            }
        }
        if (this.poziomCzystosci < 0){
            this.poziomCzystosci = 0; //zabezpieczenie przed poziomem czystości < 0%
        }
    }
}