using System;


namespace Servicios
{
    public class ClsAritmetica : ClsMensajero
    {
        public static bool Dividir<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 atrOperando1, TipoOperando2 atrOperando2, ref TipoResultado prmResultado)
        {
            {
                double varOperando1 = default(double);
                ClsConversor.Convertir(atrOperando1, ref varOperando1);

                double varOperando2 = default(double);
                ClsConversor.Convertir(atrOperando1, ref varOperando2);

                if (ClsConversor.Convertir(atrOperando1, ref varOperando1) && ClsConversor.Convertir(atrOperando2, ref varOperando2))
                {
                    if (ClsConversor.Convertir<double, TipoResultado>(varOperando1 / varOperando2, ref prmResultado))
                    {
                        return true;
                    }
                }
                prmResultado = default(TipoResultado);
                ponerAsunto("Error");
                ponerMensaje("No es posible realizar la División debido a" + darMensaje());
                return false;
            }
        }
        public static bool Multiplicar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 atrOperando1, TipoOperando2 atrOperando2, ref TipoResultado prmResultado)
        {
            double varOperando1 = default(double);
            ClsConversor.Convertir(atrOperando1, ref varOperando1);

            double varOperando2 = default(double);
            ClsConversor.Convertir(atrOperando1, ref varOperando2);

            if (ClsConversor.Convertir(atrOperando1, ref varOperando1) && ClsConversor.Convertir(atrOperando2, ref varOperando2))
            {
                if (ClsConversor.Convertir<double, TipoResultado>(varOperando1 * varOperando2, ref prmResultado))
                {
                    return true;
                }
            }
            prmResultado = default(TipoResultado);
            ponerAsunto("Error");
            ponerMensaje("No es posible realizar la Multiplicación debido a" + darMensaje());
            return false;
        }
        public static bool Restar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 atrOperando1, TipoOperando2 atrOperando2, ref TipoResultado prmResultado)
        {
            double varOperando1 = default(double);
            ClsConversor.Convertir(atrOperando1, ref varOperando1);

            double varOperando2 = default(double);
            ClsConversor.Convertir(atrOperando1, ref varOperando2);

            if (ClsConversor.Convertir(atrOperando1, ref varOperando1) && ClsConversor.Convertir(atrOperando2, ref varOperando2))
            {
                try
                {
                    if (ClsConversor.Convertir<double, TipoResultado>(checked((double)(varOperando1 - varOperando2)), ref prmResultado))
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
        public static bool Sumar<TipoOperando1, TipoOperando2, TipoResultado>(TipoOperando1 atrOperando1, TipoOperando2 atrOperando2, ref TipoResultado prmResultado)
        {
            short varOperando1 = default(short);
            ClsConversor.Convertir(atrOperando1, ref varOperando1);

            short varOperando2 = default(short);
            ClsConversor.Convertir(atrOperando1, ref varOperando2);

            if (ClsConversor.Convertir(atrOperando1, ref varOperando1) && ClsConversor.Convertir(atrOperando2, ref varOperando2))
            {
                try
                {
                    if (ClsConversor.Convertir<short, TipoResultado>(checked((short)(varOperando1 + varOperando2)), ref prmResultado))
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
