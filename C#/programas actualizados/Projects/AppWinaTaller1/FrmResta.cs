using System;
using System.Windows.Forms;
using Servicios;
namespace AppWinCalculadora.Presentacion.Formulario
{   
    public partial class FrmResta : Form
    {
        int cmpOperando1; int cmpOperando2; int cmpResultado;
        public FrmResta()
        {
            InitializeComponent();
        }
        private void cdmRestar_Click(object sender, EventArgs e)
        {
           
            if (ClsAritmetica.Restar(cmpOperando1, cmpOperando2, ref cmpResultado))
            {
                txtResultado.Text = cmpResultado.ToString();
            }
            else 
            {
                MessageBox.Show("No es posible Restar un"+typeof(float)+"y un"+typeof(long)+"Esperando un"+typeof(double));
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

        private void label1_Click(object sender, EventArgs e)
        {

        }

        private void txtResultado_TextChanged(object sender, EventArgs e)
        {

        }
    }
}
