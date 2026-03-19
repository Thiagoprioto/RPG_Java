package historia;

import inputs.MenuAction;

public class Historia_RPG implements MenuAction{

        public void execute() throws InterruptedException {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("                 O DESPERTAR DO ABISMO                      ");
        System.out.println("------------------------------------------------------------");

        System.out.println("[NARRADOR]: O sol se pôs há três dias, mas a aurora recusa-se");
        System.out.println("            a surgir no horizonte de Aethelgard.");
        Thread.sleep(5000);

        System.out.println("");
        System.out.println("[NARRADOR]: O silêncio das florestas é interrompido apenas pelo");
        System.out.println("            som metálico de armaduras distantes e o eco de");
        System.out.println("            antigas profecias que voltaram a ser sussurradas.");
        Thread.sleep(5000);

        System.out.println("");
        System.out.println("[NARRADOR]: Você desperta em uma taverna em ruínas. Em sua mão,");
        System.out.println("            um amuleto pulsando uma luz gélida e um mapa que");
        System.out.println("            não deveria existir.");
        Thread.sleep(5000);
        
        System.out.println("");
        System.out.println("[NARRADOR]: O destino do reino não está escrito nas estrelas,");
        System.out.println("            mas no sangue que você está disposto a derramar.");
        System.out.println("------------------------------------------------------------\n");
        Thread.sleep(5000);
    }
}
