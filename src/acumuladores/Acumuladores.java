package acumuladores;

public class Acumuladores {

	/**
	 * Dada una matriz de enteros y un número, verifica si existe alguna fila 
	 * donde todos sus elementos sean múltiplos del número recibido por 
	 * parámetro.
	 * 
	 * Si la matriz está vacía o si el número no es positivo, devuelve falso.
	 * 
	 * @param mat
	 * @param num
	 * @return
	 */
	public boolean todosMultiplosEnAlgunaFila(int[][] mat, int num) { 
		if (num <= 0 || mat.length == 0)
			return false;
		
		boolean filaSonTodosMultiplos = false;
				
		for (int fila = 0; fila < mat.length; fila++) {
			boolean todosMultiplos = true;
			for(int col = 0; col < mat[0].length; col++)
				todosMultiplos = todosMultiplos && (mat[fila][col] % num == 0);
		
			filaSonTodosMultiplos = filaSonTodosMultiplos || todosMultiplos;
		}
		return filaSonTodosMultiplos;
	
	}
	
	/**
	 * Dado 2 matrices se verifica si hay intersección entre las filas de cada
	 * matriz, fila a fila.
	 * 
	 * Si las matrices tienen distinta cantidad de filas o si alguna matriz 
	 * está vacía, devuelve falso.
	 * 
	 * @param mat1
	 * @param mat2
	 * @return
	 */
	public boolean hayInterseccionPorFila(int[][] mat1, int[][]mat2) { 
		if (mat1.length == 0 || mat2.length == 0 || mat1.length != mat2.length) 
            return false;
        
        boolean hayInterseccion = true,
        		interseccionEnFila = false;
        
        for (int fila = 0; fila < mat1.length; fila++) {
            for (int col = 0; col < mat1[fila].length; col++) {
                	interseccionEnFila = interseccionEnFila || nroExisteEnFila(mat2[fila], mat1[fila][col]); //funcion aux
            }
            hayInterseccion = hayInterseccion && interseccionEnFila;
        }
        return hayInterseccion;   
	}
	//funcion aux verifica que el nro este en ambas filas
	private boolean nroExisteEnFila(int[] mat2, int nro) { 
		boolean nroEstaEnFila = false;
		for(int col = 0; col < mat2.length; col++)
			nroEstaEnFila = nroEstaEnFila || (nro == mat2[col]);
		
		return nroEstaEnFila;
	}
	
	/**
	 * Dada una matriz y el índice de una columna, se verifica si existe alguna
	 * fila cuya suma de todos sus elementos sea mayor estricto que la suma de
	 * todos los elementos de la columna indicada por parámetro.
	 * 
	 * Si el índice de la columna es inválido o la matriz está vacía, devuelve 
	 * falso.
	 * 
	 * @param mat
	 * @param nColum
	 * @return
	 */
	public boolean algunaFilaSumaMasQueLaColumna(int[][] mat, int nColum) { 
		if (mat.length == 0 || nColum > mat[0].length - 1 || nColum < 0)
			return false;
		
		boolean filaQueSumaMas = false;
		int sumaCol = sumaDeColumna(mat, nColum), //funcion aux 
			sumaFila;
		
		for(int fila = 0; fila < mat.length; fila++) {
			sumaFila = 0;
			for(int col = 0; col < mat[0].length; col++) {
				sumaFila = sumaFila + mat[fila][col];
			}
			filaQueSumaMas = filaQueSumaMas ||(sumaFila > sumaCol);
		}
		
		
		return filaQueSumaMas;
	}
	//funcion aux para la suma de elementos de la columna
	private int sumaDeColumna(int[][] mat, int nColum) { 
		int suma = 0;
		for(int fila = 0; fila < mat.length; fila++)
			suma = suma + mat[fila][nColum];
		return suma;
	
	}
	
	/**
	 * Dadas 2 matrices, se verifica si hay intersección entre las columnas de
	 * cada matriz, columna a columna.
	 * 
	 * Si las matrices tienen distinta cantidad de columnas o alguna matriz 
	 * está vacía, devuelve falso. 
	 * 
	 * @param mat1
	 * @param mat2
	 * @return
	 */
	public boolean hayInterseccionPorColumna(int[][] mat, int[][]mat2) { 
		if(mat.length == 0 || mat2.length == 0 || mat[0].length != mat2[0].length)
			return false;
		
		boolean interseccionEnMatriz = true,
				interseccionEnColumna;
		for(int col = 0; col < mat[0].length; col++) {
			interseccionEnColumna = false;
			for(int fila = 0; fila < mat.length; fila++) {
				interseccionEnColumna = interseccionEnColumna || nroExisteEnCol(mat2, col, mat[fila][col]); //funcion aux 
			}
			interseccionEnMatriz = interseccionEnMatriz && interseccionEnColumna;
		}
		return interseccionEnMatriz;
	}
	//funcion aux q verifica q el nro este en la columna en ambas matrices
	private boolean nroExisteEnCol(int[][] mat2, int col, int nro) { 
		boolean nroEstaEnCol = false;
		for(int fila = 0; fila < mat2.length; fila++)
			nroEstaEnCol = nroEstaEnCol || (nro == mat2[fila][col]);
		
		return nroEstaEnCol;
	}
}
