using System;
using System.Windows.Forms;
using Servicios;
namespace AppWinCalculadora.Presentacion.Formulario
{   
    public partial class FrmSuma : Form
    {
        int cmpOperando1; int cmpOperando2; int cmpResultado;
        public FrmSuma()
        {
            InitializeComponent();
        }
        private void cdmSumar_Click(object sender, EventArgs e)
        {
                      
            if (ClsAritmetica.Sumar(cmpOperando1, cmpOperando2, ref cmpResultado))
            {
                txtResultado.Text = cmpResultado.ToString();
            }
            else 
            {
                MessageBox.Show("No es posible Sumar un"+typeof(float)+"y un"+typeof(long)+"Esperando un"+typeof(double));
            }
        } 
        private void txtOperando1_TextChanged(object sender, EventArgs e)
        {
            if (ClsConversor.Convertir(txtOperando1.Text,ref cmpOperando1)==false)
            {
                MessageBox.Show(ClsMensajero.darMensaje(),ClsMensajero.darAsunto());
                txtOperando1.Text = "0";            
            }


        }
        private void txtOperando2_TextChanged(object sender, EventArgs e)
        {
            if (ClsConversor.Convertir(txtOperando2.Text, ref cmpOperando2) == false)
            {
                MessageBox.Show(ClsMensajero.darMensaje(),ClsMensajero.darAsunto());
                txtOperando2.Text = "0";
            }


        }

        private void FrmSuma_Load(object sender, EventArgs e)
        {

        }
    }
}
