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
package ardwloop.demo;

import ardwloop.demo.controller.DemoController;
import ardwloop.demo.model.CustomPortSelector;

public class DemoApp {

    static void main(String[] args) {

        // Replace the empty String with the actual system name of
        // any port to force its selection
        CustomPortSelector selector = new CustomPortSelector("");

        DemoController controller = new DemoController(selector);
        controller.launch();
    }

}
