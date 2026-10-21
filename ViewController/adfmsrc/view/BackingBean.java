package view;

import javax.faces.event.ActionEvent;

import oracle.adf.share.ADFContext;
import oracle.adf.view.rich.component.rich.layout.RichPanelGroupLayout;
import oracle.adf.view.rich.context.AdfFacesContext;

public class BackingBean {
    private RichPanelGroupLayout rootPanelBind;
    private ManagedBean managedProperty1;

    public void setManagedProperty1(ManagedBean managedProperty1) {
        this.managedProperty1 = managedProperty1;
    }

    public ManagedBean getManagedProperty1() {
        return managedProperty1;
    }

    public BackingBean() {
    }

    public void showHideForm(ActionEvent actionEvent) {
        // Add event code here...
        managedProperty1.setDispForm(!managedProperty1.isDispForm());
        AdfFacesContext.getCurrentInstance().addPartialTarget(rootPanelBind);
    }

    public void setRootPanelBind(RichPanelGroupLayout rootPanelBind) {
        this.rootPanelBind = rootPanelBind;
    }

    public RichPanelGroupLayout getRootPanelBind() {
        return rootPanelBind;
    }
}
