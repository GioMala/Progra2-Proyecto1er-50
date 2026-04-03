package co.edu.uptcsoft.modelo;

/**
 * Representa un registro del catalogo CUPS usado por Colmedica.
 */
public class Cup {

    /** Codigo principal del registro. */
    private String codigo;

    /** Codigo sin puntos para busquedas simples. */
    private String codigoSinPuntos;

    /** Nombre o descripcion del registro. */
    private String nombre;

    /** Tipo del registro dentro de la jerarquia CUPS. */
    private String tipo;

    /** Seccion a la que pertenece. */
    private String seccion;

    /** Capitulo al que pertenece. */
    private String capitulo;

    /** Grupo al que pertenece. */
    private String grupo;

    /** Primer nivel de subgrupo. */
    private String subgrupoNivel1;

    /** Segundo nivel de subgrupo. */
    private String subgrupoNivel2;

    /** Fuente normativa del catalogo. */
    private String fuente;

    /** Nombre de la aseguradora objetivo. */
    private String aseguradora;

    /**
     * Constructor vacio requerido por JSON.
     */
    public Cup() {
    }

    /**
     * Obtiene el codigo principal.
     *
     * @return codigo del registro.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Actualiza el codigo principal.
     *
     * @param codigo nuevo codigo.
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el codigo sin puntos.
     *
     * @return codigo simplificado.
     */
    public String getCodigoSinPuntos() {
        return codigoSinPuntos;
    }

    /**
     * Actualiza el codigo sin puntos.
     *
     * @param codigoSinPuntos nuevo codigo simplificado.
     */
    public void setCodigoSinPuntos(String codigoSinPuntos) {
        this.codigoSinPuntos = codigoSinPuntos;
    }

    /**
     * Obtiene el nombre del registro.
     *
     * @return nombre del registro.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre del registro.
     *
     * @param nombre nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el tipo del registro.
     *
     * @return tipo dentro del catalogo.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Actualiza el tipo del registro.
     *
     * @param tipo nuevo tipo.
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Obtiene la seccion asociada.
     *
     * @return seccion del registro.
     */
    public String getSeccion() {
        return seccion;
    }

    /**
     * Actualiza la seccion asociada.
     *
     * @param seccion nueva seccion.
     */
    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    /**
     * Obtiene el capitulo asociado.
     *
     * @return capitulo del registro.
     */
    public String getCapitulo() {
        return capitulo;
    }

    /**
     * Actualiza el capitulo asociado.
     *
     * @param capitulo nuevo capitulo.
     */
    public void setCapitulo(String capitulo) {
        this.capitulo = capitulo;
    }

    /**
     * Obtiene el grupo asociado.
     *
     * @return grupo del registro.
     */
    public String getGrupo() {
        return grupo;
    }

    /**
     * Actualiza el grupo asociado.
     *
     * @param grupo nuevo grupo.
     */
    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    /**
     * Obtiene el primer subgrupo.
     *
     * @return subgrupo nivel 1.
     */
    public String getSubgrupoNivel1() {
        return subgrupoNivel1;
    }

    /**
     * Actualiza el primer subgrupo.
     *
     * @param subgrupoNivel1 nuevo subgrupo nivel 1.
     */
    public void setSubgrupoNivel1(String subgrupoNivel1) {
        this.subgrupoNivel1 = subgrupoNivel1;
    }

    /**
     * Obtiene el segundo subgrupo.
     *
     * @return subgrupo nivel 2.
     */
    public String getSubgrupoNivel2() {
        return subgrupoNivel2;
    }

    /**
     * Actualiza el segundo subgrupo.
     *
     * @param subgrupoNivel2 nuevo subgrupo nivel 2.
     */
    public void setSubgrupoNivel2(String subgrupoNivel2) {
        this.subgrupoNivel2 = subgrupoNivel2;
    }

    /**
     * Obtiene la fuente normativa.
     *
     * @return fuente del catalogo.
     */
    public String getFuente() {
        return fuente;
    }

    /**
     * Actualiza la fuente normativa.
     *
     * @param fuente nueva fuente.
     */
    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    /**
     * Obtiene la aseguradora asociada.
     *
     * @return nombre de la aseguradora.
     */
    public String getAseguradora() {
        return aseguradora;
    }

    /**
     * Actualiza la aseguradora asociada.
     *
     * @param aseguradora nueva aseguradora.
     */
    public void setAseguradora(String aseguradora) {
        this.aseguradora = aseguradora;
    }
}
