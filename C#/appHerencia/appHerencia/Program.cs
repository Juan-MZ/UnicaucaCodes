namespace appHerencia
{
    class Program
    {
        static void Main(string[] args)
        {
            //clsBase varObjBase1 = new clsBase();
            //clsBase varObjBase2 = new clsBase();
            //clsBase.atrPublicoEstatico = 3;
            //varObjBase1.atrPublico = 4;
            /**************************************/
            clsDerivada varObjDerivada1 = new clsDerivada();
            clsDerivada.atrPublicoEstatico = 1111;
            varObjDerivada1.atrPublico = 5555;
            clsDerivada varObjDerivada2 = new clsDerivada();
        }
    }
}
