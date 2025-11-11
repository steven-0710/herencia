public calss main {
    public static void main (string[]args) {
        empleado emp1 = new empleado ()

        //empleado usando setters
        empleado.setNombre("Harold");
        empleado.setEdad(23);
        empleado.setSexo('M');
        empleado.setPeso(70.5);
        empleado.setAltura(1.77);

        System.out.println("datos de la persona:");
        empleado.printlnmessage();

        //empleado usando getters
        empleado.setEmpresa("criptcoin");
        empleado.setsalario(30000);
        empleado.setpuesto("administrador");
        System.out.println("datos del empleado:");
        empleado.printlnmessage();

     }
} 

file: empleado.java
--- a/file:///c%3A/users/hfk/onedrive/herencia%20y%20polimorfismo/empleado.java
+++ b/file:
