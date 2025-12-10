using System;
using Servicios;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using appAlcancia.CapaDominio;

namespace appAlcancia.Presentacion.Consola
{
    public class ClsMnuConsultas : ClsMenu
    {
        #region Metodos
        public static void evMostrarSaldoCantidadeIndice()
        {
            ClsAlcancia.MostrarSaldoCantidadeIndice();
        }
        public static void evMostrarCantidadporDenominacion()
        {
            ClsAlcancia.MostrarCantidadporDenominacionEx();
        }
        public static void evMostrarSaldoCantidadporDenominacion()
        {
            ClsAlcancia.MostrarSaldoporCantidadDenominacion();
        }
        public static void evMostrarDetalleMonedasAlmacenadas()
        {
            ClsAlcancia.MostrarDetalleMonedasAlmacenadas();
        }
        public static void evMostrarInformeCompleto()
        {
            ClsAlcancia.MostrarInformeCompleto();
        }
        #endregion
        #region MnuConsultas
        protected override void Configurar()
        {
            varListaItems.Clear();
            varListaItems.Add("********************************************************************************************");
            varListaItems.Add("[MENU EXTRACTOS DE ALCANCIA]");
            varListaItems.Add("********************************************************************************************");
            varListaItems.Add("1. Saldo total, cantidad e índice de llenado.");
            varListaItems.Add("2. Saldo total y cantidad de monedas por denominación.");
            varListaItems.Add("3. Detalle de monedas almacenadas.");
            varListaItems.Add("4. Ver informe completo.");
            varListaItems.Add("5. Regresar al menú anterior....");
            varListaItems.Add("********************************************************************************************");
            darLongitudSalir();
        }
        protected override void procesar()
        {
            switch (atrOpcionElegida)
            {
                case 1:
                    ClsConsola.LimpiarPantalla();
                    evMostrarSaldoCantidadeIndice();
                    ClsConsola.EsperarTecla();
                    ; break;
                case 2:
                    ClsConsola.LimpiarPantalla();
                    ClsConsola.InsertarEncabezado("[Ejecutando: EXTRACTO DE SALDO Y CANTIDAD TOTAL DE MONEDAS POR DENOMINACION]");
                    evMostrarCantidadporDenominacion();
                    evMostrarSaldoCantidadporDenominacion();
                    ClsConsola.EsperarTecla();
                    break;
                case 3:
                    ClsConsola.LimpiarPantalla();
                    evMostrarDetalleMonedasAlmacenadas();
                    ClsConsola.EsperarTecla();
                    break;
                case 4:
                    ClsConsola.LimpiarPantalla();
                    evMostrarInformeCompleto();
                    ClsConsola.EsperarTecla();
                    break;
                case 5:
                    ClsConsola.LimpiarPantalla();
                    ClsConsola.Pausar("Ha salido del menú...");
                    break;
                case 6:
                    ClsConsola.Pausar("La opción ingresada no existe en este menú...");
                    break;
            }
        }
        #endregion
    }
}

