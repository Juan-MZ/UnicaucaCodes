using System;
using Servicios;
using appAlcancia;
using appAlcancia.CapaDominio;
using System.Collections.Generic;

namespace appAlcancia.Presentacion.Consola
{
    public class ClsMnuPrincipal : ClsMenu
    {   
        #region metodos
        protected override void Configurar()
        {
            varListaItems.Clear();
            varListaItems.Add("********************************************************************************************");            
            varListaItems.Add("[appAlcancia -MENÚ PRINCIPAL]");
            varListaItems.Add("********************************************************************************************");            
            varListaItems.Add("1.Establecer Preferencias de la Alcancia ---> ");
            varListaItems.Add("2.Introducir Moneda.");  
            varListaItems.Add("3.ExtraerMoneda."); 
            varListaItems.Add("4.Extractos.");
            varListaItems.Add("5.Salir.");
            varListaItems.Add("********************************************************************************************");            
            darLongitudSalir();
        }
        protected override void procesar()
        {
            ClsConsola.LimpiarPantalla();
            switch (atrOpcionElegida)
            {
                case 1: new ClsGestionarAlcancias();  break;
                case 2: ClsMnuGestionarMonedas.evInsertarMoneda();  break;
                case 3: ClsMnuGestionarMonedas.evExtrarMoneda(); break;
                case 4: new ClsMnuConsultas(); break;
                case 5: ClsConsola.Pausar("Ha salido del menú..."); break;
                case 6: ClsConsola.Pausar("La opción ingresada no existe en este menú..."); break;
            }
        }                  
        #endregion
    }
}
