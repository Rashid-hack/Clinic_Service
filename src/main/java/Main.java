import model.Patient;
import service.ClinicService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClinicService service = new ClinicService();

        boolean running = true;
        while (running){
            System.out.println("""
                    1. Yeni xəstə əlavə et.
                    2. Növbəni göstər.
                    3. Növbəti xəstəni çağır.
                    4. Ada görə sıralanmış siyahı.
                    5. Yaşa görə sıralanmış siyahı.
                    6. Id-yə görə sıralanmış siyahı.
                    7. Xəstəni id ilə sil.
                    8. Çıxış.""");

            try{
                System.out.print("Zəhmət olmasa seçiminizi daxil edin: ");
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice){
                    case 1:
                        try{
                            System.out.print("Xəstənin id-sini daxil edin: ");
                            int id = Integer.parseInt(scanner.nextLine());

                            System.out.print("Xəstənin adını daxil edin: ");
                            String name = scanner.nextLine();

                            System.out.print("Xəstənin yaşını daxil edin: ");
                            int age = Integer.parseInt(scanner.nextLine());

                            System.out.print("Təcilidir? ");
                            String answer = scanner.nextLine();
                            boolean urgent = answer.equalsIgnoreCase("bəli");
                            service.addPatient(new Patient(id, name, age, urgent));
                        }catch (NumberFormatException e){
                            System.out.println("Məlumatı düzgün daxil edin");
                        }

                        break;

                    case 2:
                        service.showQueue();
                        break;

                    case 3:
                        service.callNext();
                        break;

                    case 4:
                        service.showSortedByName();
                        break;

                    case 5:
                        service.showSortedByAge();
                        break;

                    case 6:
                        service.showSortedById();
                        break;

                    case 7:
                        System.out.print("Silmək istədiyiniz xəstənin id-sini daxil edin: ");
                        int ids = Integer.parseInt(scanner.nextLine());
                        service.removeById(ids);
                        break;

                    case 8:
                        running = false;
                        break;

                    default:
                        System.out.println("Yanlış seçim");
                        break;
                }
            }catch (NumberFormatException e){
                System.out.println("Yanlış seçim");
            }


        }

    }
}
