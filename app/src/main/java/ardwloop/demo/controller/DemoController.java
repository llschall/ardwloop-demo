/*
 * Copyright 2024 Laurent Schall
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package ardwloop.demo.controller;

import ardwloop.demo.model.DemoModel;
import ardwloop.demo.model.CustomPortSelector;
import ardwloop.demo.utils.DemoException;
import ardwloop.demo.view.DemoButton;
import ardwloop.demo.view.DemoView;
import org.llschall.ardwloop.ArdwloopStatus;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The Controller of the MVC pattern.
 */
public class DemoController implements ActionListener {

    final DemoModel model;
    final DemoView view;

    public DemoController(CustomPortSelector selector) {
        model = new DemoModel(selector, this::fireStateChanged);
        view = new DemoView(model, selector);
    }

    private void fireStateChanged(ArdwloopStatus status) {
        view.refresh(status);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source instanceof DemoButton button) {
            handleCommand(button.command);
            return;
        }
        throw new DemoException("Unexpected event: " + e.getClass().getName());
    }

    public void handleCommand(DemoCommands command) {
        switch (command) {
            case START -> model.start(view.getRefresher());
            case LED_ON -> model.switchLed(true);
            case LED_OFF -> model.switchLed(false);
            case SWITCH -> model.switchLed();
            case EXIT -> model.exit();
        }
    }

    public void launch() {
        view.init(this);
    }

}
