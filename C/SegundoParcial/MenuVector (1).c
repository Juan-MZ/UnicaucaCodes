#include "LibConsola.h"
#include "MenuVector.h"
void MenuLecturaeImpresion(){
	LimpiarPantalla();
	int VarOpcion=0;
	do{
		if(VarOpcion==0){
			InsertarEncabezado("[MENU Lectura e impresion de un vector de enteros]");
			EscribirTexto("\n1.Leer un vector con longitud <n>.\n2.Imprimir el Vector.\n3.salir.\n");
			InsertarSeparador("*",80);
		}
		VarOpcion=LeerEnteroConTope(1,3,"Opcion");
		switch(VarOpcion){
		case 1:
			LimpiarPantalla();
			VarLongitud=LeerVectorConLongitud(VarVector,VarLongitud);
			VarOpcion=0;
			break;
		case 2:
			LimpiarPantalla();
			ImprimirVector(VarVector,"Numeros",VarLongitud);
			VarOpcion=0;
			break;
		case 3:
			InsertarEncabezado("[AVISO]: Ha salido de este Menu.");
			break;
		}
		if(VarOpcion<1||VarOpcion>3){
			VarOpcion=0;
		}
	}while(VarOpcion!=3);
}
void MenuPrincipal(){
	int VarOpcion=0;
	do{
		if(VarOpcion==0){
			LimpiarPantalla();
			InsertarEncabezado("[MENU OPERACIONES SOBRE VECTORES]");
			EscribirTexto("\n1.Lectura e impresion de un vector de enteros.\n2.Determinar numeros primos en el vector de enteros.\n3.salir.\n");
			InsertarSeparador("*",80);
		}
		VarOpcion=LeerEnteroConTope(1,3,"Opcion");
		switch(VarOpcion){
		case 1:
			MenuLecturaeImpresion();
			VarOpcion=0;
			break;
		case 2:
			DeterminarPrimosVector(VarVector,"Vector",VarLongitud);
			VarOpcion=0;
			break;
		case 3:
			InsertarEncabezado("[AVISO]: Ha salido de este Menu.");
			EsperarTecla();
			break;
		}
		if(VarOpcion<1||VarOpcion>3){
			EsperarTecla();
		}
	}while(VarOpcion!=3);
}
