import { Link, Outlet } from "react-router-dom";

const Reminder = () => {
    return (
            <div className="App-main">
                <div className="Reminder">
                    <div className="ReminderUser">
                        <img src="person.png" alt="person" />
                        <h3>Nazwa użytkownika</h3>
                    </div>
                    <div className="ReminderTextarea">
                        <textarea></textarea>
                        <fieldset className="DaysContainer">
                            <legend>Ustaw przypomnienie</legend>
                            <div className="DaysRow">
                                <input type="checkbox" id="pon" name="days" value="pon"/>
                                <label htmlFor="pon">Pon</label>

                                <input type="checkbox" id="wt" name="days" value="wt"/>
                                <label htmlFor="wt">Wt</label>

                                <input type="checkbox" id="sr" name="days" value="sr"/>
                                <label htmlFor="sr">Śr</label>

                                <input type="checkbox" id="czw" name="days" value="czw"/>
                                <label htmlFor="czw">Czw</label>

                                <input type="checkbox" id="pt" name="days" value="pt"/>
                                <label htmlFor="pt">Pt</label>

                                <input type="checkbox" id="sob" name="days" value="sob"/>
                                <label htmlFor="sob">Sob</label>

                                <input type="checkbox" id="ndz" name="days" value="ndz"/>
                                <label htmlFor="ndz">Ndz</label>
                            </div>

                            <div className="TimeRow">
                                <label htmlFor="reminder-time">Godzina:</label>
                                <input type="time" id="reminder-time" name="reminder-time" />
                            </div>

                            <div className="FormButtons">
                                <button type="submit" className="btn-save">Zapisz</button>
                                <button type="button" className="btn-back">Powrót</button>
                                <button type="reset" className="btn-cancel">Anuluj</button>
                            </div>
                        </fieldset>
                    </div>
                </div>
            </div>
    );
};

export default Reminder;
