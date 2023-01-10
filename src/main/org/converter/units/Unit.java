package src.main.org.converter.units;

public abstract class Unit implements Unitable {
    private final Integer value;
    private final String unit_mark;
    Unit(Integer value, String unit_mark){
        this.value = value;
        this.unit_mark = unit_mark;
    }

    @Override
    public Integer getValue(){
        return this.value;
    }

    @Override
    public String getUnitMark(){
        return this.unit_mark;
    }

    @Override
    public String toString(){
        return this.getValue().toString() + " " + this.getUnitMark();
    }

}
