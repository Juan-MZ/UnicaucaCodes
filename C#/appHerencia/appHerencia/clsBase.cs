using System;

namespace appHerencia
{
    class clsBase
    {
        public int atrPublico=41173;
        private int atrPrivado;
        protected int atrProtegido;
        public static int atrPublicoEstatico;
        private static int atrPrivadoEstatico;
        protected static int atrProtegidoEstatico;
        protected clsBase()
            {
            atrPublico = 1;
            atrPrivado = 2;
            atrProtegido = 3;
            atrPublicoEstatico = 4;
            atrPrivadoEstatico = 5;
            atrProtegidoEstatico = 6;
            }
    }
}
