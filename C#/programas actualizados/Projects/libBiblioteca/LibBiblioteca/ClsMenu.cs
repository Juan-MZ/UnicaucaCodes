using System;
using Servicios;

namespace Servicios
{
    public class ClsMenu:ClsMensajero
    {
        #region Atributos
        protected string[] atrVectorItems;
        protected int atrNumeroItems;
        protected int atrOpcionSalir;
        protected int atrOpcionElegida;
        #endregion
        #region Métodos 
        public ClsMenu()
        {
            IterarMenu();
        }       
        protected virtual void procesar()
        {}
        protected virtual void Configurar()
        {}
        public void Imprimir()
        {
            ClsConsola.LimpiarPantalla();
            ClsConsola.EscribirSaltarLinea(atrVectorItems[0]);
            for (int varIterador = 1; varIterador < atrNumeroItems; varIterador++)
            {
                ClsConsola.EscribirSaltarLinea(varIterador + "." + atrVectorItems[varIterador]);
                atrOpcionSalir = atrNumeroItems-1;
            }

        }         
        public void IterarMenu()
        {
            Configurar();
            do
            {
                Imprimir();
                atrOpcionElegida = ClsConsola.Leer<int>("Seleccione una opcion");
                procesar();
            } while (atrOpcionElegida != atrOpcionSalir);
        }
       
        #endregion
    }
}
