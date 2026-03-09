/*
声明了两个成员变量 name 和 salary，并对其进行了访问和设置
 */
public class Employee {
    public String name;
    public int salary;

    //在构造器中对name赋值
    public Employee(String Name,int Salary){
        name = Name;
        salary = Salary;
    }

    //设定sarary的值
//    public void setSalary(int Salary){
//        salary = Salary;
//    }

    //打印函数
    public void Print(){
        System.out.println(name);
        System.out.println(salary);
    }

    //输出
    public static void main(String[] args){
        Employee E = new Employee("LKF",100);
//        E.setSalary(100);
        E.Print();
    }
}
/*
1.java中赋值，打印几乎都是用到函数来写
2.构造器对函数赋值要理解
 */