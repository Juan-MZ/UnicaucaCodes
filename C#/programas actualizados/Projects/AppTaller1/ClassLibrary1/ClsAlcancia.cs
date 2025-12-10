using System;
using Servicios;



namespace appAlcancia.Dominio
{
    public class ClsAlcancia:ClsMensajero
    {
        public static bool ValidarDenominacion(int prmDenominacion)
        {
            if (prmDenominacion==50 || prmDenominacion==100|| prmDenominacion==200 || prmDenominacion==500 || prmDenominacion==1000)
            return true;
            else
            {
                ponerAsunto("Error");
                ponerMensaje("El valor ingresado no corresponde a una denominacón en moneda colombiana");
                return false;
            }
        } 
    }
}
