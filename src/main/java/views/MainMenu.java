package views;

import Utils.CLIUtil;
import controllers.CustomListController;

public class MainMenu {
    CustomListController customListController;

    public MainMenu() {
        customListController = new CustomListController();
    }

    public void render() {
        int menu = 0;
        do {
            menu = CLIUtil.askForInt("1. Add Number\n2. Print Number List\n3. Get 10% lowest in list\n0. Exit");
            handleMenuInput(menu);
        } while(menu != 0);
    }

    private void handleMenuInput(int menu) {
        switch(menu) {
            case 1:
                customListController.add(CLIUtil.askForInt("Enter Number"));
                break;
            case 2:
                String result = "List angka: \n";
                for(Number num : customListController.getNumbers()) {
                    result += num + " ";
                }
                CLIUtil.showMessage(result);
                break;
            case 3:
                CLIUtil.showMessage("10% lowest in list: " + customListController.getTenPercentLowest());
                break;
            case 0:
                return;
        }
    }
}
