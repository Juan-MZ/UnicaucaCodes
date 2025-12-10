using System;


namespace Servicios
{
    public class ClsAritmetica : ClsMensajero
    {
        static double atrOperando1 = default(double); //deben ser globales            
        static double atrOperando2 = default(double);
        public static bool Dividir<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 prmOperando1, TipoOperando2 prmOperando2, ref TipoResultado prmResultado)
        {
            if (ClsConversor.Convertir(prmOperando1, ref atrOperando1) && ClsConversor.Convertir(prmOperando2, ref atrOperando2))
            {
                if (atrOperando2 != 0)
                {
                    try
                    {
                        if (ClsConversor.Convertir<double, TipoResultado>(checked((double)(atrOperando1 / atrOperando2)), ref prmResultado))
                        {
                            return true;
                        }
                    }
                    catch (OverflowException e)
                    {
                        prmResultado = default(TipoResultado);
                        ponerAsunto("Error");
                        ponerMensaje("La división no fue posible debido a: " + e.Message);
                        return false;
                    }
                }
            }

            prmResultado = default(TipoResultado);
            ponerAsunto("Error");
            ponerMensaje("No es posible realizar la  división debido a" + darMensaje());
            return false;
        }
        public static bool Multiplicar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 prmOperando1, TipoOperando2 prmOperando2, ref TipoResultado prmResultado)
        {
            if (ClsConversor.Convertir(prmOperando1, ref atrOperando1) && ClsConversor.Convertir(prmOperando2, ref atrOperando2))
            {
                try
                {
                    if (ClsConversor.Convertir<double, TipoResultado>(checked((double)(atrOperando1 * atrOperando2)), ref prmResultado))
                    {
                        return true;
                    }
                }
                catch (OverflowException e)
                {
                    prmResultado = default(TipoResultado);
                    ponerAsunto("Error");
                    ponerMensaje("La multiplicación no fue posible debido a: " + e.Message);
                    return false;
                }
            }
            prmResultado = default(TipoResultado);
            ponerAsunto("Error");
            ponerMensaje("No es posible realizar la multiplicar debido a" + darMensaje());
            return false;

        }
        public static bool Restar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 prmOperando1, TipoOperando2 prmOperando2, ref TipoResultado prmResultado)
        {         

            if (ClsConversor.Convertir(prmOperando1, ref atrOperando1) && ClsConversor.Convertir(prmOperando2, ref atrOperando2))
            {
                try
                {
                    if (ClsConversor.Convertir<double, TipoResultado>(checked((double)(atrOperando1 - atrOperando2)), ref prmResultado))
                    {
                        return true;
                    }
                }
                catch (OverflowException e)
                {
                    prmResultado = default(TipoResultado);
                    ponerAsunto("Error");
                    ponerMensaje("La resta no fue posible debido a: " + e.Message);
                    return false;
                }
            }
            prmResultado = default(TipoResultado);
            ponerAsunto("Error");
            ponerMensaje("No es posible realizar la resta debido a" + darMensaje());
            return false;


        }
        public static bool Sumar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 prmOperando1, TipoOperando2 prmOperando2, ref TipoResultado prmResultado)
        {
            if (ClsConversor.Convertir(prmOperando1, ref atrOperando1) && ClsConversor.Convertir(prmOperando2, ref atrOperando2))
            {
                try
                {
                    if (ClsConversor.Convertir<short, TipoResultado>(checked((short)(atrOperando1 + atrOperando2)), ref prmResultado))
                    {
                        return true;
                    }
                }
                catch (OverflowException e)
                {
                    prmResultado = default(TipoResultado);
                    ponerAsunto("Error");
                    ponerMensaje("La suma no fue posible debido a: " + e.Message);
                    return false;
                }
            }

            prmResultado = default(TipoResultado);
            ponerAsunto("Error");
            ponerMensaje("No es posible realizar la suma debido a" + darMensaje());
            return false;

        }
    }
}
