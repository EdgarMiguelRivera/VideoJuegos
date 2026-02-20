public class Juegos{
    private String titulo;
    private String genero;
    private String clasificacion;
    private String ano;

     //Setters
    public void setTitulo(String titulo ){
        this.titulo = titulo;
    }
    public void setGenero(String genero){
        this.genero = genero;
    }
    public void setClasificacion(String  clasificacion){
        this.clasificacion = clasificacion;
    }
    public void setAno(String ano){
        this.ano = ano;
    }

    //Getters
    public String getTitulo(){
        return this.titulo;
    }
    public String getGenero(){
        return this.genero;
    }
    public String getClasificacion(){
        return this.clasificacion;
    }
    public String getAno(){
        return this.ano;
    }
}
