public class HomeWork2Real {



        public static String permission(int age, int temperature) {
            if (age >= 20 && age <= 45) {
                if (temperature >= -20 && temperature <= 30) {
                    return "Можно идти гулять";
                }
            } else if (age < 20) {
                if (temperature >= 0 && temperature <= 28) {
                    return "Можно идти гулять";
                }
            } else if (age > 45) {
                if (temperature >= -10 && temperature <= 25) {
                    return "Можно идти гулять";
                }
            }

            return "Оставайтесь дома";
        }

        public static void main(String[] args) {
            System.out.println (permission(24,43));
            System.out.println (permission(43,234));
            System.out.println (permission(14,-234));
            System.out.println (permission(2234,24));
            System.out.println (permission(124,43));

            // Последние 2 задание Я не понял =(

        }



}


