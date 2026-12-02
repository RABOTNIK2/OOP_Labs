import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        Passport passportTemplate = new Passport("Паспорт РФ", "Иванов И.И.", LocalDate.of(2015, 6, 1), "4510", "123456", "ОВД г. Москвы");
        passportTemplate.addStamp("Прописка");

        Contract contractTemplate = new Contract("Договор аренды", "ООО Ромашка", LocalDate.of(2024, 1, 10), "ООО Лютик", 120_000.0, 12);

        Diploma diplomaTemplate = new Diploma("Диплом", "Петров П.П.", LocalDate.of(2023, 6, 30), "МГУ", "Бакалавр", true);

        registry.register("passport", passportTemplate);
        registry.register("contract", contractTemplate);
        registry.register("diploma", diplomaTemplate);

        Passport passportCopy = (Passport) registry.create("passport");
        passportCopy.setOwner("Сидоров С.С.");
        passportCopy.setSeries("4512");
        passportCopy.setNumber("654321");
        passportCopy.addStamp("Водительское удостоверение");

        Contract contractCopy = (Contract) registry.create("contract");
        contractCopy.setCounterparty("ООО Василёк");
        contractCopy.extend(6);

        Diploma diplomaCopy = (Diploma) registry.create("diploma");
        diplomaCopy.setOwner("Смирнова А.А.");

        System.out.println("=== Оригиналы ===");
        System.out.println(passportTemplate);
        System.out.println(contractTemplate);
        System.out.println(diplomaTemplate);

        System.out.println("\n=== Клоны ===");
        System.out.println(passportCopy);
        System.out.println(contractCopy);
        System.out.println(diplomaCopy);

        System.out.println("\n=== Проверка глубокого клонирования ===");
        System.out.println("Печатей в оригинале паспорта: " + passportTemplate.getStampCount());
        System.out.println("Печатей в клоне паспорта: " + passportCopy.getStampCount());
        System.out.println("Прототипов в реестре: " + registry.size());
    }
}