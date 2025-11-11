public class persona { 
     // atributos

     private string nombre;
     private int edad;
     private char sexo;
     private double peso;
     private double altura;
      
    
     public persona() {
     }

     //constructores

     public persona(string nombre, int edad, char sexo, double peso, double altura) {
            this.nombre = nombre;
            this.edad = edad;
            this.sexo = sexo;
            this.peso = peso;
        +    this.altura = altura;
     }
          
        public void printmessage() {
            System.out.println("Hola, mi nombre es"+ nombre +",tengo"+ edad +"años, mi sexo es " + sexo +",peso"+ peso +"kg y mido"+ altura +"metros.");
        }
    
     
     // captador de nombre
        public string getNOmbre() {
            return nombre;
        }

        // modificador de nombre
        public void setNombre(string nombre) {
            this.nombre = nombre;
        }

        // captador de edad
        public int getEdad() {
            return edad;
        }
        //modificador de edad
        public void setEdad(int edad) {
            this.edad = edad;
        }
        //captador de sexo
        public char getSexo() {
            return sexo;
        }
        //modificador de sexo
        public void setSexo(char sexo) {
            this.sexo = sexo;
        }
        //captador de peso
        public double getPeso() {
            return peso;
        }
        //modificador de peso
        public void setPeso(double peso) {
            this.peso = peso;
        }
        //captador de altura
        public double getAltura() {
            return altura;
        }
        //modificador de altura
        public void setAltura(double altura) {
            this.altura = altura;
        }



}