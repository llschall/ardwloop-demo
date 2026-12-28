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
package ardwloop.demo.view;

import org.llschall.ardwloop.motor.AbstractLoop;

public class DemoRefresher extends AbstractLoop {

    final DemoView view;

    protected DemoRefresher(DemoView view) {
        super("Refresher");
        this.view = view;
    }

    @Override
    public void loop() {
        view.refresh();
    }

    @Override
    public void close() {
        // do nothing
    }
}
