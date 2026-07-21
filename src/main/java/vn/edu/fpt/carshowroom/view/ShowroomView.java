package vn.edu.fpt.carshowroom.view;

import vn.edu.fpt.carshowroom.model.CustomerRequest;

public interface ShowroomView {
    CustomerRequest readRequest();

    void showRequest(CustomerRequest request);

    void showSuccess(String message);

    void showError(String message);
}
