using System;
using System.Collections.Generic;
using Servicios;
using appAlcancia.CapaDominio;

using System.Text;
using System.Threading.Tasks;

namespace appAlcancia.Presentacion.Consola
{
  public class ClsGestionarAlcancias : ClsMenu
    {       
        #region metodos
        public static void evConfigurarCapacidad()
        {            
            ClsControlador.darControlador().DarAlcancia().ConfigurarCapacidadDeMonedas();
        }
        public static void evConfigurarDenominaciones()
        {
            ClsControlador.darControlador().DarAlcancia().ConfigurarDenominacionesAceptadas();
        }
        private static void evEstadoAlcancia()
        {
            ClsControlador.darControlador().DarAlcancia().EstadoAlcancia();
        }
        #endregion
        #region MnuPreferencias
        protected override void Configurar()
        {            
            varListaItems.Clear();
            varListaItems.Add("********************************************************************************************");
            varListaItems.Add("[MENU PREFERENCIAS DE ALCANCIA]");
            varListaItems.Add("********************************************************************************************");            
            varListaItems.Add("1. Establecer Capacidad de Monedas.");
            varListaItems.Add("2. Establecer Denominaciones Aceptadas.");
            varListaItems.Add("3. Ver Preferencias y Estado de la Alcancia.");
            varListaItems.Add("4. Regresar al Menu Anterior....");
            varListaItems.Add("********************************************************************************************");
            ClsConsola.InsertarSeparador("*", 80);
            darLongitudSalir();
            
        }        
        protected override void procesar()
        {
            ClsConsola.LimpiarPantalla();
            switch (atrOpcionElegida)
            {
                case 1: evConfigurarCapacidad();    break;
                case 2: evConfigurarDenominaciones();       break;
                case 3: evEstadoAlcancia();   break;
                case 4: ClsConsola.Pausar("Ha salido del menú..."); break;
                case 5: ClsConsola.Pausar("La opción ingresada no existe en este menú..."); break;
            }
        }
        #endregion

    }
}
