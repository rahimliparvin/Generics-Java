public class Container //<T>
{
//    private  T cargo;
//
//    public T getCargo() {
//        return cargo;
//    }
//
//    public void setCargo(T cargo) {
//        this.cargo = cargo;
//    }

    public static  <T> void transport(T cargo){
        System.out.println("Cargo: " + cargo);
    }

}
