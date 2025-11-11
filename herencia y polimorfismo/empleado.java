public class empleado extends persona {
    private string empresa;
    private int salario;
    private string puesto;

    // constructor
    public empleado(){

    }


    public empleado(string nombre,int edad, char sexo, double peso, double altura,string empresa, int salario, string puesto) {
        super(nombre,edad,sexo,peso,altura);
        this.empresa = empresa;
        this.salario = salario;
        this.puesto = puesto;
    }

    public void printlnmessage() {
        super.printlnmessage();
        System.out.println("trabajo en la empresa "+ empresa +",gano" +salario +"y soy"+ puesto);
    }

    // captador de empresa
    public string getEmpresa(){
        return empresa;
    }
    //modificador de empresa
    public void setEmpresa(string empresa) {
        this.empresa=empresa;
    }
    //captador de salario
    public int getsalario() {
        return salario;
    }
    //modificador de salario
    public void setsalario(int salario) {
        this.salario=salario;
    }
    //captador de puesto
    public string getPuesto() {
        return puesto;
    }
    //modificador de puesto
    public void setpuesto(string puesto) {
        this.puesto=puesto;
    }

}     