package Model;

import java.util.Objects;

/**
 * Esta clase define el objeto gato que se utilizara como base del proyecto para
 * comparar las estructuras de datos
 *
 */
public class Gato implements Comparable<Gato> {

    private String name;
    private Integer age;

    public Gato(String name, Integer age) {

        this.name = name;
        this.age = age;
    }

    /**
     * Define el orden natural de los objetos Gato. Primero se compara por
     * nombre y, en caso de igualdad, por edad. Este orden es usado por
     * estructuras {@link Set}.
     */
    @Override
    public int compareTo(Gato o) {
        int cName = this.name.compareTo(o.name);
        if (cName != 0) {
            return cName;
        }
        return this.age.compareTo(o.age);

    }

    /**
     * Genera el código hash consistente con equals(). Necesario para el
     * correcto funcionamiento de HashSet y HashMap.
     *
     * @return
     */
    @Override
    public int hashCode() {
        return Objects.hash(age, name);
    }

    /**
     * Determina si dos objetos {@link Gato} son lógicamente iguales. Se utiliza en
     * estructuras basadas en hash como HashSet.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Gato other = (Gato) obj;
        return Objects.equals(age, other.age) && Objects.equals(name, other.name);
    }

}
