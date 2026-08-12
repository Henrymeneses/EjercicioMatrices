public class metodos {
    public int[][] LLenarMatrizEntera(int[][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++){
                m[i][j] = (int) (Math.random() * 50 + 1);
            }
        }
        return m;
    }
    

    public void MostrarMatrizEntera(int[][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++){
                System.out.println("-" + m[i][j]);
            }
            System.out.println("--------------------------------------");
        }
    }
    
    public ObjMatriz[][] LlenarMatrizObjetual(ObjMatriz[][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++){
                ObjMatriz o = new ObjMatriz();
                o.setDato((int) (Math.random() * 50 + 1));
                m[i][j]=o;
            }
            
        }
        return m;
    }
    public void MostrarMatrizObjetual(ObjMatriz[][]m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++){
                System.out.println("-" + m[i][j].getDato());
            }
            
        }
    }
}
