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
package ardwloop.demo.model;

import org.llschall.ardwloop.ArdwloopStarter;
import org.llschall.ardwloop.ArdwloopStatus;
import org.llschall.ardwloop.IArdwConfig;
import org.llschall.ardwloop.motor.AbstractLoop;
import org.llschall.ardwloop.structure.model.ArdwloopModel;

import java.util.function.Consumer;

/**
 * The Model of the MVC pattern.
 */
public class DemoModel {

    final DemoProgram program;

    ArdwloopModel model;

    final CustomPortSelector selector;

    public DemoModel(CustomPortSelector selector, Consumer<ArdwloopStatus> fireStatusChanged) {
        this.selector = selector;
        this.program = new DemoProgram(fireStatusChanged);
    }

    public void start(AbstractLoop refresher) {
        ArdwloopStarter starter = new ArdwloopStarter();
        starter.setRetryConnection(true);
        starter.setSelector(selector);
        model = starter.start(program, IArdwConfig.BAUD_9600, refresher);
    }

    public void switchLed() {
        program.switchLed();
    }

    public void switchLed(boolean isOn) {
        program.switchLed(isOn);
    }

    public int getCount() {
        return program.count.get();
    }

    public void exit() {
        System.exit(0);
    }

    public boolean isConnected() {
        return model.serialMdl.connected.get();
    }

    public String getPortName() {
        return model.serialMdl.portName.get();
    }

    public int getBaudRate() {
        return IArdwConfig.BAUD_9600;
    }

    public int getAx() {
        return program.ax.get();
    }

    public int getAy() {
        return program.ay.get();
    }

    public int getAz() {
        return program.az.get();
    }

    public int getBx() {
        return program.bx.get();
    }

    public int getBy() {
        return program.by.get();
    }

    public int getBz() {
        return program.bz.get();
    }
}