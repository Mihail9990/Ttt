// node apply-to-1.1.mjs path/to/PortalHome new-directory
// Fails before copying if the original 1.1 structure does not match.
import {readFileSync as read,writeFileSync as write,cpSync,existsSync} from 'node:fs';
import {resolve,join} from 'node:path';
import {fileURLToPath} from 'node:url';
const [source,out]=process.argv.slice(2);
if(!source||!out||existsSync(out))throw Error('Specify a source and a new output directory');
const dir='src/app/portal/home/',home=join(dir,'Home.java');
let code=read(join(source,home),'utf8').replaceAll('\r\n','\n');
let manifest=read(join(source,'AndroidManifest.xml'),'utf8');
if(!manifest.includes('android:versionName="1.1"')||!manifest.includes('package="app.portal.home"'))throw Error('Expected Portal Home 1.1');
function replace(a,b){
 if(code.split(a).length!==2)throw Error('Expected exactly one match for '+a);
 code=code.replace(a,()=>b);
}
replace('GridView grid=new GridView(this);','GridView grid=target<0?new ReturnGrid(this,this::close):new GridView(this);');
replace('    class Room extends View{',`    void layouts(){
        close();
        dialog=new AlertDialog.Builder(this).setTitle("Глубина комнаты")
          .setSingleChoiceItems(Lounge.NAMES,room.plan,(d,i)->{
            prefs.edit().putInt("layout",room.plan=i).apply();room.invalidate();d.dismiss();
          }).setNeutralButton("Ковёр",(d,k)->{
            dialog=new AlertDialog.Builder(this).setTitle("Ковёр")
              .setSingleChoiceItems(Lounge.RUGS,room.carpet,(w,i)->{
                prefs.edit().putInt("carpet",room.carpet=i).apply();room.invalidate();w.dismiss();
              }).show();
          }).setNegativeButton("Закрыть",null).show();
    }
    class Room extends View{
        final Lounge lounge=new Lounge();
        int plan=prefs.getInt("layout",1),carpet=prefs.getInt("carpet",0);`);
replace('        TextView choose=label(',`        TextView layout=label("Глубина комнаты   ·   "+Lounge.NAMES[room.plan]+"   ›",16,0xffffdbac);
        layout.setOnClickListener(v->layouts());box.addView(layout,-1,dp(54));
        TextView choose=label(`);
replace('c.translate(a,470);','c.translate(a,Lounge.TRAY);');
replace('float cy=470+', 'float cy=Lounge.TRAY+');
replace('sy>=403&&sy<635','sy>=443&&sy<675');
replace('(sy-415)/Stands.GAP','(sy-452)/Stands.GAP');
replace('c.save();c.clipPath(mask);\n            if(scene!=0)',`c.save();c.scale(1,1.33f,0,69);c.clipPath(mask);
            c.drawBitmap(bg,null,new RectF(0,0,400,800),p);
            if(scene!=0)`);
replace('sy<255+25*pow((sx-200)/200,2)','sy<311');
replace('(oy-69)*2,x*2,(y-69)*2','(oy-69)*2/1.33f,x*2,(y-69)*2/1.33f');
replace('fog.drawPoint(x*2,(y-69)*2,rub)','fog.drawPoint(x*2,(y-69)*2/1.33f,rub)');
const start=code.indexOf('            for(int i=0;i<4;i++){\n                tile(c,i,71');
const end=code.indexOf('            if(inFlight){',start);
if(start<0||end<0)throw Error('Unexpected layout');
code=code.slice(0,start)+`            lounge.draw(c,plan,carpet);
            for(int j=0;j<8;j++){
                float a=Lounge.x(plan,j),b=Lounge.y(plan,j);
                c.save();Lounge.tilt(c,j,a,b);
                tile(c,4+j,a,b,Lounge.radius(plan,j)*2,0,255);c.restore();
            }
            for(int j=0;j<4;j++)tile(c,j,64+91*j,747,52,0,255);
            carousel(c,0);carousel(c,1);
            glow(c,200,547,48,colors[style]&0x99ffffff);
            p.setColor(Color.WHITE);c.drawBitmap(buttons[style],null,new RectF(160,517,240,577),p);
`+code.slice(end);
replace('abs(sy-474)<39','abs(sy-547)<35');
replace('480-310*q','547-377*q');
if(resolve(out).startsWith(resolve(source)+'/')) throw Error('Output must be separate');
cpSync(source,out,{recursive:true,errorOnExist:true,force:false});
write(join(out,home),code);
for(const f of ['Lounge.java','ReturnGrid.java'])
 cpSync(fileURLToPath(new URL('../android/'+dir+f,import.meta.url)),join(out,dir,f));
write(join(out,'AndroidManifest.xml'),manifest.replace('versionName="1.1"','versionName="1.2"').replace('versionCode="2"','versionCode="3"'));
