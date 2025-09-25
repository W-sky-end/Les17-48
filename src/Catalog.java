import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Catalog<T> {
    private List<T> list = new ArrayList<>();

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    @Override
    public String toString() {
        return "Collection{" +
                "list=" + list +
                '}';
    }
    public void add(T t) {
        list.add(t);
    }
    public void remove(T t) {
        list.remove(t);
    }
    public void print() {
        list.forEach(System.out::println);
    }
    public T find(T t) throws ItemNotFindException {
        if(!list.contains(t)){
            throw new ItemNotFindException("Item not find" + t);
        }
        return t;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Catalog<?> catalog = (Catalog<?>) o;
        return Objects.equals(list, catalog.list);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(list);
    }
}
