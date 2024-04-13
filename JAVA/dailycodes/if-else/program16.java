class SwitchDemo{
        public static void main(String[] args){
               char data = 'B';
                System.out.println("before switch");
                switch(data){
                        case 'A' :
                System.out.println("One");
                        case 'B' :
                System.out.println("Two");
                        case 'C':
                System.out.println("Three");
                        default:
                        System.out.println("default");


                }
                System.out.println("after switch");
        }

}
