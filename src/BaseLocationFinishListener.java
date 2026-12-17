//реакция на завершение локации без передачи параметров
public interface BaseLocationFinishListener {//функциональный интерфейс
    void onLocationFinished(String locationId);// имя локации
}
