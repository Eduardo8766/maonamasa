public class ListaNomes {
    public static void main(String[] args) {

        String[] nomes = {
                "Ana", "Bruno", "Carlos", "Daniela", "Eduardo",
                "Fernanda", "Gabriel", "Helena", "Igor", "Julia",
                "Lucas", "Mariana", "Nicolas", "Paula", "Rafael"
        };

        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Posição " + i+  ": " + nomes[i]);
        }
    }
}
