public class Main {
    public static void main(String[] args) {
        Bebida cafe = new Cafe();
        Bebida cafeLeiteExtra = new LeiteExtraDecorator(cafe);
        System.out.println(cafeLeiteExtra.getDescricao());
        System.out.printf("Preço: R$ %.2f \n",cafeLeiteExtra.getPreco());

        System.out.println();

        Bebida capuccino = new Capuccino();
        Bebida capuccinoChantillyCanela= new CanelaDecorator(new ChantillyDecorator(capuccino));
        System.out.println(capuccinoChantillyCanela.getDescricao());
        System.out.printf("Preço: R$ %.2f \n", capuccinoChantillyCanela.getPreco());

        System.out.println();

        Bebida chocolateQuente = new ChocolateQuente();
        Bebida chocolateQuenteChantillyCalda = new CaldaChocolateDecorator(new ChantillyDecorator(new LeiteExtraDecorator(chocolateQuente)));
        System.out.println(chocolateQuenteChantillyCalda.getDescricao());
        System.out.printf("Preço: R$ %.2f \n", chocolateQuenteChantillyCalda.getPreco());
    }
}
