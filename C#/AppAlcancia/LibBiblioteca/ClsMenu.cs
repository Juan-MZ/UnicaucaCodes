using System;
using Servicios;
using System.Collections.Generic;
using Servicios.Mensajeria;

namespace Servicios
{
    public class ClsMenu:ClsMensajero
    {
        #region Atributos
        protected static List<string> varListaItems = new List<string>();             
        protected static int atrOpcionSalir;
        protected static int atrOpcionElegida;

        #region LongitudLista
        public static int LongitudLista()
        {
            return varListaItems.Count;
        }
        #endregion       
        public static void darLongitudSalir()
        {
            atrOpcionSalir = LongitudLista()-4;
        }      
        #endregion
        #region Métodos 
        public ClsMenu()
        {
            Iterar();
        }       
        protected virtual void procesar()
        {}
        protected virtual void Configurar() { }
       
        private void Imprimir()
        {
            ClsConsola.LimpiarPantalla();
            foreach (string varItems in varListaItems)
            { 
                Console.WriteLine(varItems);
            }

        }       
        private void Iterar()
        {
            ClsConsola.LimpiarPantalla();
            Configurar();
            do
            {
                ClsConsola.LimpiarPantalla();
                Imprimir();

                atrOpcionElegida = ClsConsola.Leer<int>("Ingrese un valor entre [1..5] para <Opcion>:=");          
                if (atrOpcionElegida == atrOpcionSalir)
                {
                    ClsConsola.MensajeEmergente("AVISO", "Ha salido de este menu.");
                }
                if (atrOpcionElegida < 1 || atrOpcionElegida > atrOpcionSalir)
                {
                    ClsConsola.MensajeEmergente("ERROR", "El dato ingresado no es valido porque esta fuera del rango entre [1...5]");                    
                    atrOpcionElegida = ClsConsola.Leer<int>("Ingrese un valor entre [1..5] para <Opcion>:=");
                    if (atrOpcionElegida == atrOpcionSalir)
                    {
                        ClsConsola.MensajeEmergente("AVISO", "Ha salido de este menu.");
                    }
                }
                if (atrOpcionElegida >= 1 && atrOpcionElegida < atrOpcionSalir)
                {
                    int varAuxOpcionElegida = atrOpcionElegida;
                    procesar();
                    Configurar();
                    atrOpcionElegida = varAuxOpcionElegida;
                }
            } while (atrOpcionElegida != atrOpcionSalir);
        }

        #endregion
    }
}
