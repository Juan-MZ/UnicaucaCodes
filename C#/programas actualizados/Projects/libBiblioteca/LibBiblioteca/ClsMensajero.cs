using System;

namespace Servicios
{
   public class ClsMensajero
    {
        static string atrAsunto;
        static string  atrMensaje;
        protected static void ponerMensaje(string prmValor)
        {
            atrMensaje = prmValor;
        }
        public static string darMensaje()
        {
            return atrMensaje;
        }
        protected static void ponerAsunto(string prmValor)
        {
            atrAsunto = prmValor;
        }
        public static string darAsunto()
        {
            return atrAsunto;
        }
    }
}
