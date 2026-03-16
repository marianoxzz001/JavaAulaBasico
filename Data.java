public class Data(){
    int dia, mes, ano;

    public boolean comparaData(Data d){
        if(d.dia != this.dia){
            return false;
        }
        if(d.mes != this.mes){
            return false;
        }

        if(d.ano != this.ano){
            return false;
        }
    }


    public int difData(){


        return 0;
    }
}