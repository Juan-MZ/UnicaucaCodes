using System;
using Servicios.Mensajeria;
namespace Servicios
{
    public class ClsValidador:ClsMensajero
    {
        public static bool Convertir<TipoOrigen, TipoDestino>(TipoOrigen prmDatoOrigen, ref TipoDestino prmDatoDestino)
        {
            try
            {
                prmDatoDestino = (TipoDestino)Convert.ChangeType(prmDatoOrigen, typeof(TipoDestino));
                return true;
            }
            catch (Exception e)
            {
                ponerAsunto("Error:");
                ponerMensaje("El dato "+ typeof(TipoOrigen).ToString() + "no pudo convertirse a" +typeof(TipoDestino).ToString()+"debido a:"+e);//Mensaje incorrecto;
                prmDatoDestino = default(TipoDestino);
                return false;
            }
        }
        public static bool EstaNumeroEntre(int prmNumero, int prmTopeInferior, int prmTopeSuperior)
        {
            if (prmNumero >= prmTopeInferior && prmNumero <= prmTopeSuperior)
                return true;
            return false;
        }
    }
}

