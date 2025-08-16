import os

# Función para leer un archivo .txt y contar sus líneas, palabras y caracteres
def analizar_archivo(ruta):
    try:
        with open(ruta, "r", encoding="utf-8") as f:
            lineas = f.readlines()
            num_lineas = len(lineas)
            num_palabras = sum(len(linea.split()) for linea in lineas)
            num_caracteres = sum(len(linea) for linea in lineas)
        return num_lineas, num_palabras, num_caracteres
    except:
        return 0, 0, 0  # si no se puede leer el archivo devolvemos ceros

# Función para recorrer una carpeta y subcarpetas buscando archivos .txt
def buscar_txt(carpeta):
    archivos_txt = []
    for raiz, _, archivos in os.walk(carpeta):
        for archivo in archivos:
            if archivo.lower().endswith(".txt"):
                archivos_txt.append(os.path.join(raiz, archivo))
    return archivos_txt

# Función que muestra los resultados en forma de tabla
def mostrar_resultados(resultados):
    print(f"{'Archivo':40} {'Líneas':7} {'Palabras':9} {'Caracteres'}")
    print("-" * 70)
    total_lineas = total_palabras = total_caracteres = 0

    for nombre, lineas, palabras, caracteres in resultados:
        print(f"{nombre:40} {lineas:<7} {palabras:<9} {caracteres}")
        total_lineas += lineas
        total_palabras += palabras
        total_caracteres += caracteres

    print("-" * 70)
    print(f"{'TOTAL':40} {total_lineas:<7} {total_palabras:<9} {total_caracteres}")

# Programa principal
if __name__ == "__main__":
    carpeta = input("Ingrese la ruta de la carpeta: ").strip()
    archivos = buscar_txt(carpeta)

    if not archivos:
        print("No se encontraron archivos .txt en la carpeta indicada.")
    else:
        resultados = []
        for archivo in archivos:
            lineas, palabras, caracteres = analizar_archivo(archivo)
            resultados.append((archivo, lineas, palabras, caracteres))
        mostrar_resultados(resultados)
