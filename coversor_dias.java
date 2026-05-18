import java.util.Scanner;
public static class coversor_dias  {
    public coversor_dias(coversor_dias check) {
    }

    public static void main(String[] args) {
    int num_dias = 0,  ano = 0, mes = 0, semana = 0; //las variables que se usaran para el calculo de los dias

     num_dias = calculo(num_dias,ano,mes,semana); //la llamada al metodo de calculo



}

}
    public static int calculo(int num_dias, int ano, int mes, int semana) {
        Scanner t = new Scanner(System.in);

        do{
            System.out.println("Introduce el número de días a convertir (valores mayores de 0)");
            num_dias = t.nextInt();  //aqui el usuario introduce el valor de dias que quiere calcular
        } while(num_dias <=0); //Este sirve para que no salga de aqui el usuario hasta que minserte un valor de dias superior a 0
        ano =(int)num_dias /365; //el calculo de los años que son los dias
        mes =(int)(num_dias %365)/30; //el calculo de los años que son los dias
        semana =(num_dias %365)%30; //El calculo de las semanas
        t.close();
        System.out.println("El " + num_dias + " corresponde a " + ano + " a " + mes + " m " + semana + " d."); //Enseña al usuario el resultado en base al dato que el a insertado
        System.out.println("Gracias por utilizar mi programa");
       return num_dias;

    }

void main() {
coversor_dias check = null;  // Esta variable es redundante pero no me acordaba de un mejor metodo
check = new coversor_dias(check); // aqui se llama a la clase conversor dias con la variable check

}


