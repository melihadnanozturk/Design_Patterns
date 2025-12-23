import Devices.Computer;
import Devices.Phone;
import Devices.TV;
import Subject.InformationService;

class ObserverPattern {

    void main(String[] args) {

        //creating Subject
        InformationService informationService = new InformationService();

        // creating observers
        Devices.Observer computer = new Computer();
        Devices.Observer tv = new TV();
        Devices.Observer phone = new Phone();

        // adding observers to Subject
        informationService.registerObserver(computer);
        informationService.registerObserver(tv);
        informationService.registerObserver(phone);

        //setting information message
        informationService.setInformationMessage("New information message");

        // notifying observers
        informationService.notifyObservers();


        System.out.println("----------------------------------------------");

        // removing computerDevice observer
        informationService.removeObserver(computer);

        // sending new information message to Subject
        informationService.setInformationMessage("Second information message");

        // notifying observers for new information
        informationService.notifyObservers();
    }


}