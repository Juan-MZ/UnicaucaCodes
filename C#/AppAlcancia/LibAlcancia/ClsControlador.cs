using System;
using Servicios;
using Servicios.Mensajeria;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace appAlcancia.CapaDominio
{
   public class ClsControlador:ClsMensajero
    {
        #region atributos
        private static ClsControlador atrControlador;
        private ClsAlcancia atrAlcancia = new ClsAlcancia();
        public ClsMoneda atrMoneda = new ClsMoneda();
        
        #endregion
        #region Metodos
        public Boolean RegistrarMoneda() {return true; }
        public Boolean ActualizarMoneda(){return true; }
        public Boolean EliminarMoneda() {return true; }
        public Boolean RegistrarAlcancia(){return true;  }
        public Boolean ActualizarAlcancia()
        {
            return true;
        }
        public Boolean EliminarAlcancia()
        {
            return true;
        }
        public Boolean IntroducirMoneda()
        {
            return true;
        }
        public Boolean ExtraerMoneda()
        {
            return true;
        }
        public Boolean DarSaldoTotal(int prm)
        {
            return true;
        }
        public Boolean DarConteoMonedasTotal()
        {
            return true;
        }
        public Boolean DarSaldoTotalPorDenominacion() { return true; }
        public Boolean DarConteoMonedasPorDenominacion() {return true;}
        #endregion
        #region alcancia
        public  ClsAlcancia DarAlcancia()
        {
            return atrAlcancia;
        }
        public static ClsControlador darControlador()
        {
            if (atrControlador == null)
                atrControlador = new ClsControlador();
           
          return atrControlador;
        }
        #endregion
    }
}
