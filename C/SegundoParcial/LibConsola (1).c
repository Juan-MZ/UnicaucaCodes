#include "LibConsola.h"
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
void EscribirSaltarLinea(char* prmMensaje){
	printf("\n%s",prmMensaje);
}
void InsertarSeparador(char* prmCaracter,int prmLongitud){
	for(int i=0;i<prmLongitud;i++){
		printf("%s",prmCaracter);
	}
}
int LeerEnteroConEtiqueta(int prmEntero){
	scanf("%i",&prmEntero);
	return prmEntero;
}
int LeerEntero(){
	int VarEntero;
	scanf("%i",&VarEntero);
	return VarEntero;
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
char LeerCaracter(){
	char VarCaracter;
	EscribirTexto("ingrese un caracter: ");
	scanf("%c",&VarCaracter);
	return VarCaracter;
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
