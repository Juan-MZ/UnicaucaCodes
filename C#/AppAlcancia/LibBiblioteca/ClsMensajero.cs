using System;

namespace Servicios.Mensajeria
{

   public class ClsMensajero
    {
        #region atributos
        static string atrAsunto;
        static string  atrMensaje;
        #endregion
        #region poner
        protected static void ponerAsunto(string prmValor)
        {
            atrAsunto = prmValor;
        }
        protected static void ponerMensaje(string prmValor)
        {
            atrMensaje = prmValor;
        }
        protected static void ponerMensajeEmergente(string prmTitulo, string prmTexto)
        {
            ClsConsola.InsertarSeparador("*", 100);
            ClsConsola.Escribir("[");
            ClsConsola.Escribir(prmTitulo);
            ClsConsola.Escribir("]: ");
            ClsConsola.Escribir(prmTexto);
            ClsConsola.EscribirSaltarLinea("");
            ClsConsola.InsertarSeparador("*", 100);
            ClsConsola.EsperarTecla();
        }
        #endregion
        #region dar
        public static string darMensaje()
        {
            return atrMensaje;
        }     
        public static string darAsunto()
        {
            return atrAsunto;
        }
        #endregion

    }
}
