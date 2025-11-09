class Generic16<T>
{
    private T t1;
    //generic constructor
    Generic16(T a) {
        this.t1=a;
    }
    T get(){
        return this.t1;
    }

    //now method in generic
    public <U> void show2(T t,U u)
    {
        System.out.println("The T value is : "+t);
        System.out.println("The U value is: "+u);
    }

    public void show()
    {
        System.out.println("value: "+this.t1.getClass().getName());
    }
    
    public static void main(String[] args) {

        Generic16 gen=new Generic16(100);

        gen.show();
        System.out.println(gen.get());
        
        gen.show2(10, "tata");
        
      

        
    }
}