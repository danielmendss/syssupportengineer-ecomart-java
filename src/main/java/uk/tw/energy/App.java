package uk.tw.energy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;

@SpringBootApplication
public class App {
    private static final Logger LOGGER = System.getLogger(App.class.getName());

    public static void init() {
        String asciiArt = "                                                                                                    \n" +
                "                                                                                                    \n" +
                "                                                                                                    \n" +
                "    #####   .####.    ######             ########  ###   ##  ########  ######:     :####: ###    ###\n" +
                "    #####   ######    ######             ########  ###   ##  ########  #######     ###### .##:  :##.\n" +
                "       ##  :##  ##:     ##               ##        ###:  ##  ##        ##   :##  :##:  .#  ###  ### \n" +
                "       ##  ##:  :##     ##               ##        ####  ##  ##        ##    ##  ##:        ##::##  \n" +
                "       ##  ##    ##     ##               ##        ##:#: ##  ##        ##   :##  ##.         ####   \n" +
                "       ##  ##    ##     ##               #######   ## ## ##  #######   #######:  ##          ####   \n" +
                "       ##  ##    ##     ##               #######   ## ## ##  #######   ######    ##  ####    :##:   \n" +
                "       ##  ##    ##     ##               ##        ## :#:##  ##        ##   ##.  ##. ####     ##    \n" +
                "       ##  ##:  :##     ##               ##        ##  ####  ##        ##   ##   ##:   ##     ##    \n" +
                " #:   :##  :##  ##:     ##               ##        ##  :###  ##        ##   :##  :##:  ##     ##    \n" +
                " #######    ######    ######             ########  ##   ###  ########  ##    ##:  #######     ##    \n" +
                " .#####:    .####.    ######             ########  ##   ###  ########  ##    ###   :####.     ##    \n" +
                "                                                                                                    \n" +
                "                                                                                                    \n" +
                "                                                                                                    \n";
        LOGGER.log(Level.INFO, asciiArt);
    }


    public static void main(String[] args) {
        App.init();
        SpringApplication.run(App.class, args);
    }
}
