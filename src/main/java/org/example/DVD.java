package org.example;

public class DVD extends LibraryItem{
    private int runtimeMinutes;
    public DVD(String title,int runtimeMinutes){
        super(title);
        setRuntimeMinutes(runtimeMinutes);
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
       if(runtimeMinutes<=0){
           throw new IllegalArgumentException("Runtime must be greater than 0");
       }
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
