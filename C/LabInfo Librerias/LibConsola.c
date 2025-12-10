#include "LibConsola.h"
#define T 1007
//Herramientas Basicas
void EscribirTexto(char* prmMensaje){
	printf("%s",prmMensaje);
}
void SaltarLinea(){
	printf("\n");
}
void EsperarTecla(){
	SaltarLinea();
	system("pause");
}
void EscribirSaltarLinea(char* prmMensaje){
	printf("\n%s",prmMensaje);
}
void EscribirEntero(int prmValor){
	printf("%i",prmValor);
}
void InsertarSeparador(char* prmCaracter,int prmLongitud){
	for(int i=0;i<prmLongitud;i++){
		printf("%s",prmCaracter);
	}
}
void InsertarEncabezado(char* prmEncabezado){
	InsertarSeparador("*",80);
	EscribirSaltarLinea(prmEncabezado);
	SaltarLinea();
	InsertarSeparador("*",80);
}
void MensajeEmergente(char* prmTitulo, char* prmMensaje){
	InsertarSeparador("*",80);
	printf("\n[%s]:",prmTitulo);
	EscribirTexto(prmMensaje);
	SaltarLinea();
	InsertarSeparador("*",80);
	SaltarLinea();
}
void LimpiarPantalla(){
	system("cls");
}
//Leer Variables
int LeerEntero(){
	int VarEntero;
	scanf("%i",&VarEntero);
	return VarEntero;
}
int LeerEnteroConTope(int prmTopinferior,int prmTopsuperior,char* prmEtiqueta){
	int VarEntero;
	do{
		SaltarLinea();
		printf("Ingrese un valor entre [%i..%i] para <%s>:=",prmTopinferior,prmTopsuperior,prmEtiqueta);
		scanf("%i",&VarEntero);
		if(VarEntero<prmTopinferior||VarEntero>prmTopsuperior){
			InsertarSeparador("*",80);
			printf("\n[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);		
			InsertarSeparador("*",80);
			EsperarTecla();
		}
	}while(VarEntero<prmTopinferior||VarEntero>prmTopsuperior);
	return VarEntero;	
}
char LeerCaracter(){
	char VarCaracter;
	EscribirTexto("ingrese un caracter: ");
	scanf("%c",&VarCaracter);
	return VarCaracter;
}
void LeerCadena(int prmLongitud,char prmCadena[]){
	fgets(prmCadena, prmLongitud, stdin);
}
//Determinar enteros
void EstaNumeroEntre(int prmNumero,int prmTopinferior,int prmTopsuperior){
	char* VarValidacion;
	if(prmNumero>=prmTopinferior&&prmNumero<=prmTopsuperior){
		VarValidacion=("True");
	}
	else{
		VarValidacion=("False");
		printf("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);
	}
	printf("Verificar si el numero %i se encuentra entre [%i..%i] arrojo %s\n",prmNumero,prmTopinferior,prmTopsuperior,VarValidacion);
}
void DeterminarPar(int prmEntero){
	int VarValidacion;
	VarValidacion=prmEntero%2;
	if(VarValidacion==0)
		printf("El numero %i es par.",prmEntero);
	else
		printf("El numero %i es impar.",prmEntero);
	
}
void DeterminarEdad(){
	int VarEdad;
	do{
		if(VarEdad<0)
			EscribirTexto("Valor incorrecto,porfavor intentelo de nuevo.");
		VarEdad=LeerEntero();
	}while(VarEdad<0);
	if(VarEdad>=18){
		EscribirTexto("Usted ya es mayor de edad.");
	}
	else{
		EscribirTexto("Usted aun es menor de edad.");
	}
}
//Vectores
void LeerVector(int prmVector[],char *prmEtiqueta,int prmLongitud){
	InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
	SaltarLinea();
	int Valor;
	for(int i=0;i<prmLongitud;i++){
		printf("Ingrese un valor para <%s[%i]>:=",prmEtiqueta,i);
		scanf("%i",&Valor);
		prmVector[i]=Valor;
	}
	InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
	EsperarTecla();
	system("cls");
}
int LeerVectorConTopes(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior){
	int VarVector[prmLongitud];
	InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
	for(int i=0;i<prmLongitud;i++){
		do{
			printf("Ingrese un valor entre [%i...%i] para <%s[%i]>:=",prmTopinferior,prmTopsuperior,prmEtiqueta,i);
			scanf("%i",&VarVector[i]);
			if(VarVector[i]<prmTopinferior||VarVector[i]>prmTopsuperior){
				printf("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);
			}
		}while(VarVector[i]<prmTopinferior||VarVector[i]>prmTopsuperior);
	}
	InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
	EsperarTecla();
	LimpiarPantalla();
	return VarVector[prmLongitud];
}
int LeerVectorSinRepetir(char *prmEtiqueta,int prmLongitud,int prmTopinferior,int prmTopsuperior,bool prmSinRepetir){
	int VarVector[prmLongitud];
	InsertarEncabezado("[AVISO: Ingreso de Datos al Vector]");
	for(int VarContador=0;VarContador<prmLongitud;VarContador++){
		int VarValidacion=0;
		do{
			printf("Ingrese un valor entre [%i...%i] para <%s[%i]>:=",prmTopinferior,prmTopsuperior,prmEtiqueta,VarContador);
			scanf("%i",&VarVector[VarContador]);
			if(VarVector[VarContador]<prmTopinferior||VarVector[VarContador]>prmTopsuperior){
				printf("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);
			}
			for(int VarRepetir=0;VarRepetir<VarContador;VarRepetir++){	
				if(VarVector[VarContador]==VarVector[VarRepetir]&&prmSinRepetir==true&&VarContador!=0){
					EscribirTexto("[ERROR]:El dato ingresado es igual a uno de los anteriores.\n");
					VarContador--;
					VarValidacion=1;
				}
				else{
					VarValidacion=1;
				}
				VarValidacion=0;
			}
		}while((VarVector[VarContador]<prmTopinferior||VarVector[VarContador]>prmTopsuperior)&&VarValidacion==0);
	}
	InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados al Vector.");
	EsperarTecla();
	system("cls");
	return VarVector[prmLongitud];
}
int LeerVectorConLongitud(int prmVector[],int prmLongitud){
	InsertarEncabezado("[EJECUTANDO:Lectura de un vector con longitud <n>]");
	prmLongitud=LeerLongitudVector(1,10);
	LeerVector(prmVector,"Numeros",prmLongitud);
	return prmLongitud;
}
void ImprimirVector(int prmVector[],char* prmEtiqueta,int prmLongitud){
	InsertarEncabezado("[AVISO: Impresion de Datos provenientes del vector]");
	SaltarLinea();
	for(int i=0;i<=(prmLongitud-1);i++){
		printf("<%s[%i]:=%i>\n",prmEtiqueta,i,prmVector[i]);
	}
	InsertarEncabezado("[AVISO]: Final de datos del vector");
	EsperarTecla();
	LimpiarPantalla();
}
int LeerLongitudVector(int prmTopinferior,int prmTopsuperior){
	int VarLongitud=LeerEnteroConTope(prmTopinferior,prmTopsuperior,"Longitud para nuevo vector de enteros");
	return VarLongitud;
}
void DeterminarPrimosVector(int prmVector[],char* prmEtiqueta,int prmLongitud){
	LimpiarPantalla();
	InsertarEncabezado("EJECUTANDO: Determinacion de Numeros Primos y NO Primos en un Vector con longitud <n>");
	SaltarLinea();
	for(int i=0; i<prmLongitud ; i++)       
	{
		printf("%s[%i]: %i ",prmEtiqueta,i,prmVector[i]);
		int VarContador=0;
		for(int j=1;j<=prmVector[i];j++){
			if(prmVector[i]%j==0){
				VarContador++;
			}
		}
		if(prmVector[i]>0){
			if(VarContador>2 || prmVector[i]==1){
				EscribirTexto("No es Primo");
			}
			else{
				EscribirTexto("Es Primo");
			}
			SaltarLinea();
		}
		else{
			SaltarLinea();
		}
	}
	InsertarEncabezado("[AVISO]: Fin del Informe");
}
//Matrices
void LeerMatrizConTopes(char* prmEtiqueta,int prmFilas,int prmColumnas,int prmTopinferior,int prmTopsuperior){
	InsertarEncabezado("[AVISO: Ingreso de Datos a la Matriz]");
	SaltarLinea();
	for(int i=0;i<prmFilas;i++){
		for(int j=0;j<prmColumnas;j++){
			do{
				printf("Ingrese un valor entre [%i...%i] para <%s[%i][%i]>:=",prmTopinferior,prmTopsuperior,prmEtiqueta,i,j);
				scanf("%i",&VarMatriz[i][j]);
				if(VarMatriz[i][j]<prmTopinferior||VarMatriz[i][j]>prmTopsuperior){
					printf("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);
				}
			}while(VarMatriz[i][j]<prmTopinferior||VarMatriz[i][j]>prmTopsuperior);
		}
	}
	InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados a la Matriz.");
	EsperarTecla();
	LimpiarPantalla();
}
void LeerMatrizSinRepetir(char *prmEtiqueta,int prmFilas,int prmColumnas,int prmTopinferior,int prmTopsuperior,bool prmSinRepetir){
	InsertarEncabezado("[AVISO: Ingreso de Datos a la Matriz]");
	SaltarLinea();
	for(int VarContador1=0;VarContador1<prmFilas;VarContador1++){
		for(int VarContador2=0;VarContador2<prmColumnas;VarContador2++){
			VarValidacion=0;
			do{
				printf("Ingrese un valor entre [%i...%i] para <%s[%i][%i]>:=",prmTopinferior,prmTopsuperior,prmEtiqueta,VarContador1,VarContador2);
				scanf("%i",&VarMatriz[VarContador1][VarContador2]);
				if(VarMatriz[VarContador1][VarContador2]<prmTopinferior||VarMatriz[VarContador1][VarContador2]>prmTopsuperior){
					printf("[ERROR]:El dato ingresado no es valido porque esta fuera del rango entre [%i..%i]\n",prmTopinferior,prmTopsuperior);
				}
				int VarValidacion1=0;
				do{
					for(int VarRepetir1=0;VarRepetir1<prmFilas;VarRepetir1++){
						for(int VarRepetir2=0;VarRepetir2<prmColumnas;VarRepetir2++){
							if((VarMatriz[VarContador1][VarContador2]==VarMatriz[VarRepetir1][VarRepetir2])&&prmSinRepetir==true&&(VarRepetir2!=VarContador2)){
								EscribirTexto("[ERROR]:El dato ingresado es igual a uno de los anteriores.\n");
								VarValidacion1=1;
								VarValidacion=1;
							}
							else{
								VarValidacion1=1;
								VarValidacion=1;
							}
						}
					}
				}while(VarValidacion1==0);
			}while((VarMatriz[VarContador1][VarContador2]<prmTopinferior||VarMatriz[VarContador1][VarContador2]>prmTopsuperior)||VarValidacion==0);
		}
	}
	InsertarEncabezado("[CONFIRMACION]: Datos Correctamente ingresados a la Matriz.");
	EsperarTecla();
	system("cls");
}
void LeerMatriz(int prmMatriz[][T],int prmFilas, int prmColumnas){
	for(int i=0;i<prmFilas;i++){
		for(int j=0;j<prmColumnas;j++){
			printf("Ingrese el elemento en la posicion [%i][%i]: ",i,j);
			scanf("%i",&prmMatriz[i][j]);
		}
	}
}
void MostrarMatriz(int prmMatriz[][T],int prmFilas, int prmColumnas){
	printf("\nMatriz:\n");
	for(int i=0;i<prmFilas;i++){
		for(int j=0;j<prmColumnas;j++){
			printf("[%i]",prmMatriz[i][j]);
		}
		SaltarLinea();
	}
}
void llenadoAutomatico(int prmMatriz[][T],int prmFilas, int prmColumnas){
	for(int i=0;i<prmFilas;i++){
		for(int j=0;j<prmColumnas;j++){
			if((i+j)%2==0)
				prmMatriz[i][j]=1;
			else
				prmMatriz[i][j]=0;
		}
	}
}
void llenadoReAutomatico(int prmMatriz[][T],int prmFilas, int prmColumnas){
	int VarContador=1;
	for(int i=0;i<prmFilas;i++){
		if(i%2==0){
			for(int j=0;j<prmColumnas;j++){
				prmMatriz[i][j]=VarContador;
				VarContador++;
			}
		}
		else{
			for(int j=prmColumnas-1;j>=0;j--){
				prmMatriz[i][j]=VarContador;
				VarContador++;
			}
		}
	}
}
