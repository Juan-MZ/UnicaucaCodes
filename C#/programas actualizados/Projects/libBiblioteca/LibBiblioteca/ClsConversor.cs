using System;

namespace Servicios
{
    public class ClsConversor:ClsMensajero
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
    }
}

